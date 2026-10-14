package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;

/** A policy breach allocation. Its code is unique within a tenant. */
public final class PolicyBreachAllocation {
    private String code;
    private String title;
    private double margin;
    private final int valueDate;
    private final String contactEmail;
    private String checksum;
    private final boolean visible;
    private final String country;
    private final int priority;
    private PolicyBreachAllocationStatus status;

    public PolicyBreachAllocation(
            String code,
            String title,
            double margin,
            int valueDate,
            String contactEmail,
            String checksum,
            boolean visible,
            String country,
            int priority,
            PolicyBreachAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.valueDate = valueDate;
        this.contactEmail = contactEmail;
        this.checksum = checksum;
        this.visible = visible;
        this.country = country;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public int getPriority() {
        return priority;
    }

    public PolicyBreachAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachAllocationStatus status) {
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

    public boolean canMoveTo(PolicyBreachAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PolicyBreachAllocationStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == PolicyBreachAllocationStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PolicyBreachAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netExposure() {
        return Math.round(margin * (double) priority * 100.0) / 100.0;
    }

    public PolicyBreachAllocation copy() {
        return new PolicyBreachAllocation(
                code,
                title,
                margin,
                valueDate,
                contactEmail,
                checksum,
                visible,
                country,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
