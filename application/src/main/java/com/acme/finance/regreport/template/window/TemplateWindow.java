package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;

/** A template window. Its code is unique within a tenant. */
public final class TemplateWindow {
    private String code;
    private String label;
    private double exposure;
    private final String segment;
    private final String country;
    private final String phone;
    private final String name;
    private final String ownerId;
    private final boolean active;
    private TemplateWindowStatus status;

    public TemplateWindow(
            String code,
            String label,
            double exposure,
            String segment,
            String country,
            String phone,
            String name,
            String ownerId,
            boolean active,
            TemplateWindowStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.segment = segment;
        this.country = country;
        this.phone = phone;
        this.name = name;
        this.ownerId = ownerId;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }

    public String getPhone() {
        return phone;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isActive() {
        return active;
    }

    public TemplateWindowStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TemplateWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TemplateWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return exposure;
    }

    public TemplateWindow copy() {
        return new TemplateWindow(code, label, exposure, segment, country, phone, name, ownerId, active, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
