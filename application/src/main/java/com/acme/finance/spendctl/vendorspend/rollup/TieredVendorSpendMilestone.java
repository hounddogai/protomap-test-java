package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;

/** One tiered vendor spend milestone, with what the planners need to act on it. */
public final class TieredVendorSpendMilestone {
    private final String code;
    private String label;
    private final String currency;
    private String source;
    private final String description;
    private final double weight;
    private final double principal;
    private int createdAt;
    private final int expiresAt;
    private final int limit;
    private TieredVendorSpendMilestoneStatus status;

    public TieredVendorSpendMilestone(
            String code,
            String label,
            String currency,
            String source,
            String description,
            double weight,
            double principal,
            int createdAt,
            int expiresAt,
            int limit,
            TieredVendorSpendMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.source = source;
        this.description = description;
        this.weight = weight;
        this.principal = principal;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.limit = limit;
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

    public String getCurrency() {
        return currency;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getLimit() {
        return limit;
    }

    public TieredVendorSpendMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(TieredVendorSpendMilestoneStatus status) {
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

    public boolean canMoveTo(TieredVendorSpendMilestoneStatus next) {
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
                return next == TieredVendorSpendMilestoneStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredVendorSpendMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered vendor spend milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round((double) createdAt * principal * 100.0) / 100.0;
    }

    public TieredVendorSpendMilestone copy() {
        return new TieredVendorSpendMilestone(
                code,
                label,
                currency,
                source,
                description,
                weight,
                principal,
                createdAt,
                expiresAt,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
