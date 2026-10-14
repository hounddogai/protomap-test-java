package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.text.Text;

/** A regional template tier. Its code is unique within a tenant. */
public final class RegionalTemplateTier {
    private final String code;
    private String name;
    private double exposure;
    private String entityCode;
    private final boolean active;
    private double approvalLimit;
    private RegionalTemplateTierStatus status;

    public RegionalTemplateTier(
            String code,
            String name,
            double exposure,
            String entityCode,
            boolean active,
            double approvalLimit,
            RegionalTemplateTierStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.entityCode = entityCode;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public RegionalTemplateTierStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTemplateTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalTemplateTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalTemplateTierStatus.REOPENED || next == RegionalTemplateTierStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RegionalTemplateTierStatus.REOPENED || next == RegionalTemplateTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RegionalTemplateTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalTemplateTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional template tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional template tier", code);
    }

    public double weightedLoad() {
        return Math.round((exposure + approvalLimit) * 100.0) / 100.0;
    }

    public RegionalTemplateTier copy() {
        return new RegionalTemplateTier(code, name, exposure, entityCode, active, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
