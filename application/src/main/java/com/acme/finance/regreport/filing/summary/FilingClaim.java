package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.text.Text;

/** One filing claim, with what the planners need to act on it. */
public final class FilingClaim {
    private String code;
    private final String title;
    private final double fxRate;
    private final double cost;
    private final String region;
    private String currency;
    private int quantity;
    private final int batchSize;
    private FilingClaimStatus status;

    public FilingClaim(
            String code,
            String title,
            double fxRate,
            double cost,
            String region,
            String currency,
            int quantity,
            int batchSize,
            FilingClaimStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.cost = cost;
        this.region = region;
        this.currency = currency;
        this.quantity = quantity;
        this.batchSize = batchSize;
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

    public double getFxRate() {
        return fxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getRegion() {
        return region;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public FilingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(FilingClaimStatus status) {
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

    public boolean canMoveTo(FilingClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing claim", code);
    }

    public double netVolume() {
        return Math.round(fxRate * (double) quantity * 100.0) / 100.0;
    }

    public FilingClaim copy() {
        return new FilingClaim(code, title, fxRate, cost, region, currency, quantity, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
