package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.text.Text;

/** A regional receipt rule. Its code is unique within a tenant. */
public final class RegionalReceiptRule {
    private String code;
    private String title;
    private double cost;
    private int attempts;
    private int updatedAt;
    private final int capacity;
    private int version;
    private final double weight;
    private RegionalReceiptRuleStatus status;

    public RegionalReceiptRule(
            String code,
            String title,
            double cost,
            int attempts,
            int updatedAt,
            int capacity,
            int version,
            double weight,
            RegionalReceiptRuleStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.attempts = attempts;
        this.updatedAt = updatedAt;
        this.capacity = capacity;
        this.version = version;
        this.weight = weight;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getWeight() {
        return weight;
    }

    public RegionalReceiptRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalReceiptRuleStatus status) {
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

    public boolean canMoveTo(RegionalReceiptRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalReceiptRuleStatus.PUBLISHED;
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
                return next == RegionalReceiptRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalReceiptRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional receipt rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt - cost) * 100.0) / 100.0;
    }

    public RegionalReceiptRule copy() {
        return new RegionalReceiptRule(code, title, cost, attempts, updatedAt, capacity, version, weight, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
