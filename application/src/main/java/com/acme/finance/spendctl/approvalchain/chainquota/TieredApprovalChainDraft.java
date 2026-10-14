package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;

/** The record of a tiered approval chain draft and its current status. */
public final class TieredApprovalChainDraft {
    private final String code;
    private String label;
    private final boolean visible;
    private final double cost;
    private final boolean active;
    private double budget;
    private String segment;
    private TieredApprovalChainDraftStatus status;

    public TieredApprovalChainDraft(
            String code,
            String label,
            boolean visible,
            double cost,
            boolean active,
            double budget,
            String segment,
            TieredApprovalChainDraftStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.cost = cost;
        this.active = active;
        this.budget = budget;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCost() {
        return cost;
    }

    public boolean isActive() {
        return active;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public TieredApprovalChainDraftStatus getStatus() {
        return status;
    }

    public void setStatus(TieredApprovalChainDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredApprovalChainDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredApprovalChainDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered approval chain draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered approval chain draft", code);
    }

    public double effectiveValue() {
        return Math.round((budget - cost) * 100.0) / 100.0;
    }

    public TieredApprovalChainDraft copy() {
        return new TieredApprovalChainDraft(code, label, visible, cost, active, budget, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
