package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;

/** A rolling scenario notice. Its code is unique within a tenant. */
public final class RollingScenarioNotice {
    private final String code;
    private final String name;
    private final double taxRate;
    private final double fxRate;
    private final String currency;
    private final int quantity;
    private final String title;
    private final double approvalLimit;
    private final double cost;
    private RollingScenarioNoticeStatus status;

    public RollingScenarioNotice(
            String code,
            String name,
            double taxRate,
            double fxRate,
            String currency,
            int quantity,
            String title,
            double approvalLimit,
            double cost,
            RollingScenarioNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.fxRate = fxRate;
        this.currency = currency;
        this.quantity = quantity;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCost() {
        return cost;
    }

    public RollingScenarioNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RollingScenarioNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingScenarioNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RollingScenarioNoticeStatus.REVOKED || next == RollingScenarioNoticeStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingScenarioNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling scenario notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((fxRate + cost) * 100.0) / 100.0;
    }

    public RollingScenarioNotice copy() {
        return new RollingScenarioNotice(
                code,
                name,
                taxRate,
                fxRate,
                currency,
                quantity,
                title,
                approvalLimit,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
