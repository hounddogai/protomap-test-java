package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.text.Text;

/** The record of a tiered liquidity budget and its current status. */
public final class TieredLiquidityBudget {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String description;
    private final String summary;
    private final double discount;
    private final String ownerId;
    private final String unit;
    private int revision;
    private final String contactEmail;
    private final int version;
    private TieredLiquidityBudgetStatus status;

    public TieredLiquidityBudget(
            String code,
            String name,
            double ceiling,
            String description,
            String summary,
            double discount,
            String ownerId,
            String unit,
            int revision,
            String contactEmail,
            int version,
            TieredLiquidityBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.description = description;
        this.summary = summary;
        this.discount = discount;
        this.ownerId = ownerId;
        this.unit = unit;
        this.revision = revision;
        this.contactEmail = contactEmail;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getDescription() {
        return description;
    }

    public String getSummary() {
        return summary;
    }

    public double getDiscount() {
        return discount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getVersion() {
        return version;
    }

    public TieredLiquidityBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLiquidityBudgetStatus status) {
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

    public boolean canMoveTo(TieredLiquidityBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredLiquidityBudgetStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                return next == TieredLiquidityBudgetStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredLiquidityBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered liquidity budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered liquidity budget", code);
    }

    public double adjustedTotal() {
        return Math.round(discount * (double) version * 100.0) / 100.0;
    }

    public TieredLiquidityBudget copy() {
        return new TieredLiquidityBudget(
                code,
                name,
                ceiling,
                description,
                summary,
                discount,
                ownerId,
                unit,
                revision,
                contactEmail,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
