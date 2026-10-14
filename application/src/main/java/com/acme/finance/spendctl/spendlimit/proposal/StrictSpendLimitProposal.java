package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;

/** A strict spend limit proposal. Its code is unique within a tenant. */
public final class StrictSpendLimitProposal {
    private String code;
    private String title;
    private String label;
    private final String region;
    private final String description;
    private final double ceiling;
    private final String unit;
    private final double principal;
    private final boolean visible;
    private final double amount;
    private double cost;
    private StrictSpendLimitProposalStatus status;

    public StrictSpendLimitProposal(
            String code,
            String title,
            String label,
            String region,
            String description,
            double ceiling,
            String unit,
            double principal,
            boolean visible,
            double amount,
            double cost,
            StrictSpendLimitProposalStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.region = region;
        this.description = description;
        this.ceiling = ceiling;
        this.unit = unit;
        this.principal = principal;
        this.visible = visible;
        this.amount = amount;
        this.cost = cost;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getRegion() {
        return region;
    }

    public String getDescription() {
        return description;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getAmount() {
        return amount;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public StrictSpendLimitProposalStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSpendLimitProposalStatus status) {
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

    public boolean canMoveTo(StrictSpendLimitProposalStatus next) {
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
                return next == StrictSpendLimitProposalStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == StrictSpendLimitProposalStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictSpendLimitProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict spend limit proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round(ceiling * cost * 100.0) / 100.0;
    }

    public StrictSpendLimitProposal copy() {
        return new StrictSpendLimitProposal(
                code,
                title,
                label,
                region,
                description,
                ceiling,
                unit,
                principal,
                visible,
                amount,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
