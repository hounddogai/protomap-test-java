package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.text.Text;

/** A weighted covenant claim as the covenant team keeps it. */
public final class WeightedCovenantClaim {
    private final String code;
    private final String title;
    private final double cost;
    private int endsAt;
    private final double taxRate;
    private final double weight;
    private final String ownerId;
    private WeightedCovenantClaimStatus status;

    public WeightedCovenantClaim(
            String code,
            String title,
            double cost,
            int endsAt,
            double taxRate,
            double weight,
            String ownerId,
            WeightedCovenantClaimStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.endsAt = endsAt;
        this.taxRate = taxRate;
        this.weight = weight;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public WeightedCovenantClaimStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCovenantClaimStatus status) {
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

    public boolean canMoveTo(WeightedCovenantClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == WeightedCovenantClaimStatus.ARCHIVED;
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

    public void moveTo(WeightedCovenantClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted covenant claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((weight + taxRate) * 100.0) / 100.0;
    }

    public WeightedCovenantClaim copy() {
        return new WeightedCovenantClaim(code, title, cost, endsAt, taxRate, weight, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
