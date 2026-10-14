package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.text.Text;

/** A distribution claim. Its code is unique within a tenant. */
public final class DistributionClaim {
    private String code;
    private String name;
    private final double budget;
    private final int quantity;
    private final double fxRate;
    private final double score;
    private final int batchSize;
    private String phone;
    private DistributionClaimStatus status;

    public DistributionClaim(
            String code,
            String name,
            double budget,
            int quantity,
            double fxRate,
            double score,
            int batchSize,
            String phone,
            DistributionClaimStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.quantity = quantity;
        this.fxRate = fxRate;
        this.score = score;
        this.batchSize = batchSize;
        this.phone = phone;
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

    public double getBudget() {
        return budget;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getScore() {
        return score;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public DistributionClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionClaimStatus status) {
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

    public boolean canMoveTo(DistributionClaimStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(DistributionClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round((budget + fxRate) * 100.0) / 100.0;
    }

    public DistributionClaim copy() {
        return new DistributionClaim(code, name, budget, quantity, fxRate, score, batchSize, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
