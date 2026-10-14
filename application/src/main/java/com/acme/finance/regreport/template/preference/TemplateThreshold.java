package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.text.Text;

/** The record of a template threshold and its current status. */
public final class TemplateThreshold {
    private final String code;
    private final String name;
    private final int limit;
    private String ownerId;
    private double margin;
    private final int valueDate;
    private String phone;
    private TemplateThresholdStatus status;

    public TemplateThreshold(
            String code,
            String name,
            int limit,
            String ownerId,
            double margin,
            int valueDate,
            String phone,
            TemplateThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.ownerId = ownerId;
        this.margin = margin;
        this.valueDate = valueDate;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public TemplateThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateThresholdStatus status) {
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

    public boolean canMoveTo(TemplateThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TemplateThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TemplateThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) limit * margin * 100.0) / 100.0;
    }

    public TemplateThreshold copy() {
        return new TemplateThreshold(code, name, limit, ownerId, margin, valueDate, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
