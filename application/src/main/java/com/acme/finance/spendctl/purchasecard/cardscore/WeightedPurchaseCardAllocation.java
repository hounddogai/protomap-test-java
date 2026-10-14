package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A weighted purchase card allocation. Its code is unique within a tenant. */
public final class WeightedPurchaseCardAllocation {
    private String code;
    private final String label;
    private final String ownerId;
    private final boolean archived;
    private final String title;
    private final double margin;
    private final Map<String, String> attributes;
    private WeightedPurchaseCardAllocationStatus status;

    public WeightedPurchaseCardAllocation(
            String code,
            String label,
            String ownerId,
            boolean archived,
            String title,
            double margin,
            Map<String, String> attributes,
            WeightedPurchaseCardAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.archived = archived;
        this.title = title;
        this.margin = margin;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public WeightedPurchaseCardAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPurchaseCardAllocationStatus status) {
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

    public boolean canMoveTo(WeightedPurchaseCardAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedPurchaseCardAllocationStatus.GRANTED;
            }
            case GRANTED -> {
                return next == WeightedPurchaseCardAllocationStatus.REVOKED || next == WeightedPurchaseCardAllocationStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == WeightedPurchaseCardAllocationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPurchaseCardAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted purchase card allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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
        return margin;
    }

    public WeightedPurchaseCardAllocation copy() {
        return new WeightedPurchaseCardAllocation(code, label, ownerId, archived, title, margin, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
