package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a template record and its current status. */
public final class TemplateRecord {
    private String code;
    private String name;
    private final String ownerId;
    private final Map<String, String> attributes;
    private final double margin;
    private TemplateRecordStatus status;

    public TemplateRecord(
            String code,
            String name,
            String ownerId,
            Map<String, String> attributes,
            double margin,
            TemplateRecordStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.attributes = attributes;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMargin() {
        return margin;
    }

    public TemplateRecordStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TemplateRecordStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == TemplateRecordStatus.REVOKED || next == TemplateRecordStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return margin;
    }

    public TemplateRecord copy() {
        return new TemplateRecord(code, name, ownerId, attributes, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
