package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;

/** One rolling provision agreement, with what the planners need to act on it. */
public final class RollingProvisionAgreement {
    private String code;
    private String name;
    private String timezone;
    private final String notes;
    private final String label;
    private final int tenorDays;
    private final boolean approved;
    private final String region;
    private final boolean visible;
    private final String title;
    private final double budget;
    private RollingProvisionAgreementStatus status;

    public RollingProvisionAgreement(
            String code,
            String name,
            String timezone,
            String notes,
            String label,
            int tenorDays,
            boolean approved,
            String region,
            boolean visible,
            String title,
            double budget,
            RollingProvisionAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.notes = notes;
        this.label = label;
        this.tenorDays = tenorDays;
        this.approved = approved;
        this.region = region;
        this.visible = visible;
        this.title = title;
        this.budget = budget;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getNotes() {
        return notes;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public RollingProvisionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RollingProvisionAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingProvisionAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingProvisionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling provision agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((double) tenorDays * budget * 100.0) / 100.0;
    }

    public RollingProvisionAgreement copy() {
        return new RollingProvisionAgreement(
                code,
                name,
                timezone,
                notes,
                label,
                tenorDays,
                approved,
                region,
                visible,
                title,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
