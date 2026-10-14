package com.acme.finance.regreport.template.window;

/** How screens and exports show a template window. */
public record TemplateWindowView(
        String codeText,
        String label,
        String exposureText,
        String segment,
        String country,
        String phone,
        String name,
        String ownerId,
        String active,
        String statusLabel) {}
