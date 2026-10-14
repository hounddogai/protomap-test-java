package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.text.Text;

/** One legacy rating proposal, with what the planners need to act on it. */
public final class LegacyRatingProposal {
    private String code;
    private final String name;
    private final String costCenter;
    private String unit;
    private final double budget;
    private LegacyRatingProposalStatus status;

    public LegacyRatingProposal(
            String code,
            String name,
            String costCenter,
            String unit,
            double budget,
            LegacyRatingProposalStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.unit = unit;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getBudget() {
        return budget;
    }

    public LegacyRatingProposalStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRatingProposalStatus status) {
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

    public boolean canMoveTo(LegacyRatingProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyRatingProposalStatus.REVOKED || next == LegacyRatingProposalStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LegacyRatingProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyRatingProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy rating proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return budget;
    }

    public LegacyRatingProposal copy() {
        return new LegacyRatingProposal(code, name, costCenter, unit, budget, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
