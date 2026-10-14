package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;

/** A weighted driver proposal. Its code is unique within a tenant. */
public final class WeightedDriverProposal {
    private final String code;
    private final String title;
    private int startsAt;
    private final double floorValue;
    private final String label;
    private final double weight;
    private final double taxRate;
    private WeightedDriverProposalStatus status;

    public WeightedDriverProposal(
            String code,
            String title,
            int startsAt,
            double floorValue,
            String label,
            double weight,
            double taxRate,
            WeightedDriverProposalStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.floorValue = floorValue;
        this.label = label;
        this.weight = weight;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public WeightedDriverProposalStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedDriverProposalStatus status) {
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

    public boolean canMoveTo(WeightedDriverProposalStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedDriverProposalStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == WeightedDriverProposalStatus.RESOLVED || next == WeightedDriverProposalStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == WeightedDriverProposalStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedDriverProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted driver proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round((taxRate - (double) startsAt) * 100.0) / 100.0;
    }

    public WeightedDriverProposal copy() {
        return new WeightedDriverProposal(code, title, startsAt, floorValue, label, weight, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
