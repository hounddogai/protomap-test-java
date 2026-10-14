package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;

/** One default headcount plan claim, with what the planners need to act on it. */
public final class DefaultHeadcountPlanClaim {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final boolean approved;
    private int revision;
    private final double discount;
    private final double margin;
    private final int graceDays;
    private final int tenorDays;
    private DefaultHeadcountPlanClaimStatus status;

    public DefaultHeadcountPlanClaim(
            String code,
            String label,
            String contactEmail,
            boolean approved,
            int revision,
            double discount,
            double margin,
            int graceDays,
            int tenorDays,
            DefaultHeadcountPlanClaimStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.approved = approved;
        this.revision = revision;
        this.discount = discount;
        this.margin = margin;
        this.graceDays = graceDays;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMargin() {
        return margin;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public DefaultHeadcountPlanClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultHeadcountPlanClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultHeadcountPlanClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultHeadcountPlanClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default headcount plan claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "default headcount plan claim", code);
    }

    public double effectiveValue() {
        return Math.round(((double) graceDays + discount) * 100.0) / 100.0;
    }

    public DefaultHeadcountPlanClaim copy() {
        return new DefaultHeadcountPlanClaim(
                code,
                label,
                contactEmail,
                approved,
                revision,
                discount,
                margin,
                graceDays,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
