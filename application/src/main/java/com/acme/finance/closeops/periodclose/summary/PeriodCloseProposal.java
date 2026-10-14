package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;

/** A period close proposal. Its code is unique within a tenant. */
public final class PeriodCloseProposal {
    private final String code;
    private final String title;
    private final String entityCode;
    private final double ceiling;
    private final String glAccount;
    private final String segment;
    private final double rate;
    private final String name;
    private final String unit;
    private final double floorValue;
    private PeriodCloseProposalStatus status;

    public PeriodCloseProposal(
            String code,
            String title,
            String entityCode,
            double ceiling,
            String glAccount,
            String segment,
            double rate,
            String name,
            String unit,
            double floorValue,
            PeriodCloseProposalStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.glAccount = glAccount;
        this.segment = segment;
        this.rate = rate;
        this.name = name;
        this.unit = unit;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public double getRate() {
        return rate;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PeriodCloseProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseProposalStatus status) {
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

    public boolean canMoveTo(PeriodCloseProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PeriodCloseProposalStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == PeriodCloseProposalStatus.COMPLETED || next == PeriodCloseProposalStatus.CANCELLED;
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
                return next == PeriodCloseProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "period close proposal", code);
    }

    public double projectedTotal() {
        return Math.round(ceiling * floorValue * 100.0) / 100.0;
    }

    public PeriodCloseProposal copy() {
        return new PeriodCloseProposal(
                code,
                title,
                entityCode,
                ceiling,
                glAccount,
                segment,
                rate,
                name,
                unit,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
