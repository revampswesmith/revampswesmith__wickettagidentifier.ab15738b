/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.wicket.markup;

//import java.lang.ref.WeakReference;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.HashMap;
//import java.util.Iterator;
//import java.util.List;
//import java.util.Map;
//
//import org.apache.wicket.Component;
//import org.apache.wicket.behavior.Behavior;
//import org.apache.wicket.markup.parser.XmlTag;
//import org.apache.wicket.markup.parser.XmlTag.TagType;
//import org.apache.wicket.markup.parser.filter.HtmlHandler;
//import org.apache.wicket.request.Response;
//import org.apache.wicket.util.lang.Generics;
//import org.apache.wicket.util.string.AppendingStringBuffer;
//import org.apache.wicket.util.string.StringValue;
//import org.apache.wicket.util.string.Strings;
//import org.apache.wicket.util.value.IValueMap;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;


/**
 * A subclass of MarkupElement which represents a "significant" markup tag, such as a component open
 * tag. Insignificant markup tags (those which are merely concerned with markup formatting
 * operations and do not denote components or component nesting) are coalesced into instances of
 * RawMarkup (also a subclass of MarkupElement).
 *
 * @author Jonathan Locke
 */
public class ComponentTag // extends MarkupElement
{

    /** True if a href attribute is available and autolinking is on */
    private final static int AUTOLINK = 0x0001;

    /** True, if attributes have been modified or added */
    private final static int MODIFIED = 0x0002;

    /** If true, then the MarkupParser will ignore (remove) it. Temporary working variable */
    private final static int IGNORE = 0x0004;

    /** If true, then the tag contain an automatically created wicket id */
    private final static int AUTO_COMPONENT = 0x0008;

    /** Some HTML tags are allow to have no close tag, e.g. 'br' */
    private final static int NO_CLOSE_TAG = 0x0010;

    /** Render the tag as RawMarkup even if no Component can be found */
    public final static int RENDER_RAW = 0x0020;

    String name;

    public ComponentTag(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}