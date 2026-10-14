package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.text.Text;

/** A global consolidation claim. Its code is unique within a tenant. */
public final class GlobalConsolidationClaim {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String ownerId;
    private final String source;
    private final String timezone;
    private final String category;
    private final double floorValue;
    private final double amount;
    private final String description;
    private GlobalConsolidationClaimStatus status;

    public GlobalConsolidationClaim(
            String code,
            String name,
            double ceiling,
            String ownerId,
            String source,
            String timezone,
            String category,
            double floorValue,
            double amount,
            String description,
            GlobalConsolidationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.ownerId = ownerId;
        this.source = source;
        this.timezone = timezone;
        this.category = category;
        this.floorValue = floorValue;
        this.amount = amount;
        this.description = description;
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

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public GlobalConsolidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalConsolidationClaimStatus status) {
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

    public boolean canMoveTo(GlobalConsolidationClaimStatus next) {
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
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == GlobalConsolidationClaimStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalConsolidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global consolidation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((floorValue + amount) * 100.0) / 100.0;
    }

    public GlobalConsolidationClaim copy() {
        return new GlobalConsolidationClaim(
                code,
                name,
                ceiling,
                ownerId,
                source,
                timezone,
                category,
                floorValue,
                amount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
