package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;

/** One rating proposal, with what the planners need to act on it. */
public final class RatingProposal {
    private final String code;
    private String name;
    private final double ratio;
    private final double principal;
    private int quantity;
    private final boolean active;
    private final boolean approved;
    private RatingProposalStatus status;

    public RatingProposal(
            String code,
            String name,
            double ratio,
            double principal,
            int quantity,
            boolean active,
            boolean approved,
            RatingProposalStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.principal = principal;
        this.quantity = quantity;
        this.active = active;
        this.approved = approved;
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

    public double getRatio() {
        return ratio;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public RatingProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RatingProposalStatus status) {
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

    public boolean canMoveTo(RatingProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingProposalStatus.VALIDATED || next == RatingProposalStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RatingProposalStatus.PUBLISHED || next == RatingProposalStatus.RETIRED;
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

    public void moveTo(RatingProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round((double) quantity * ratio * 100.0) / 100.0;
    }

    public RatingProposal copy() {
        return new RatingProposal(code, name, ratio, principal, quantity, active, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
