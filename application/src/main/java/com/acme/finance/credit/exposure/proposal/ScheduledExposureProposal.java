package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.text.Text;

/** A scheduled exposure proposal as the exposure team keeps it. */
public final class ScheduledExposureProposal {
    private final String code;
    private final String label;
    private final boolean active;
    private final double principal;
    private int expiresAt;
    private final String unit;
    private ScheduledExposureProposalStatus status;

    public ScheduledExposureProposal(
            String code,
            String label,
            boolean active,
            double principal,
            int expiresAt,
            String unit,
            ScheduledExposureProposalStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.principal = principal;
        this.expiresAt = expiresAt;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getUnit() {
        return unit;
    }

    public ScheduledExposureProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledExposureProposalStatus status) {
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

    public boolean canMoveTo(ScheduledExposureProposalStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledExposureProposalStatus.IN_REVIEW || next == ScheduledExposureProposalStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ScheduledExposureProposalStatus.RESOLVED || next == ScheduledExposureProposalStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == ScheduledExposureProposalStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledExposureProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled exposure proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedLoad() {
        return Math.round((double) expiresAt * principal * 100.0) / 100.0;
    }

    public ScheduledExposureProposal copy() {
        return new ScheduledExposureProposal(code, label, active, principal, expiresAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
