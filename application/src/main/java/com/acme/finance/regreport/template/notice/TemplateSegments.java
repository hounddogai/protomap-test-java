package com.acme.finance.regreport.template.notice;

public final class TemplateSegments {
    private TemplateSegments() {}

    /** Starts a template segment in status proposed. */
    public static TemplateSegment newTemplateSegment(String code, String name) {
        return new TemplateSegment(code, name, 0, "", 0, false, 0, 0.0, 0, 0.0, TemplateSegmentStatus.PROPOSED);
    }
}
