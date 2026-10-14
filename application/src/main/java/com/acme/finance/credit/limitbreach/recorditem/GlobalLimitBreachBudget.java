package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A global limit breach budget. Its code is unique within a tenant. */
public final class GlobalLimitBreachBudget {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final double principal;
    private final String checksum;
    private final String ledgerCode;
    private final String category;
    private int updatedAt;
    private final Map<String, String> attributes;
    private final double discount;
    private final String description;
    private GlobalLimitBreachBudgetStatus status;

    public GlobalLimitBreachBudget(
            String code,
            String name,
            double approvalLimit,
            double principal,
            String checksum,
            String ledgerCode,
            String category,
            int updatedAt,
            Map<String, String> attributes,
            double discount,
            String description,
            GlobalLimitBreachBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.checksum = checksum;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.updatedAt = updatedAt;
        this.attributes = attributes;
        this.discount = discount;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public GlobalLimitBreachBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLimitBreachBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalLimitBreachBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == GlobalLimitBreachBudgetStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalLimitBreachBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global limit breach budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global limit breach budget", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveExposure() {
        return Math.round((principal - discount) * 100.0) / 100.0;
    }

    public GlobalLimitBreachBudget copy() {
        return new GlobalLimitBreachBudget(
                code,
                name,
                approvalLimit,
                principal,
                checksum,
                ledgerCode,
                category,
                updatedAt,
                attributes,
                discount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
