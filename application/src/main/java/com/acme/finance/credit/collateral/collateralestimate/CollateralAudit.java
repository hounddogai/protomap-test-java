package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a collateral audit and its current status. */
public final class CollateralAudit {
    private final String code;
    private final String title;
    private final String category;
    private final Map<String, String> attributes;
    private final String description;
    private final String ownerId;
    private final double amount;
    private CollateralAuditStatus status;

    public CollateralAudit(
            String code,
            String title,
            String category,
            Map<String, String> attributes,
            String description,
            String ownerId,
            double amount,
            CollateralAuditStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.attributes = attributes;
        this.description = description;
        this.ownerId = ownerId;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public CollateralAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralAuditStatus status) {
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

    public boolean canMoveTo(CollateralAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CollateralAuditStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == CollateralAuditStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CollateralAuditStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CollateralAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CollateralAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double measuredValue() {
        return amount;
    }

    public CollateralAudit copy() {
        return new CollateralAudit(code, title, category, attributes, description, ownerId, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
