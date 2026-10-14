package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** The record of a lease estimate and its current status. */
public final class LeaseEstimate {
    private final String code;
    private String label;
    private final int quantity;
    private String description;
    private final String ownerId;
    private final List<String> tags;
    private final String counterparty;
    private final Map<String, String> attributes;
    private LeaseEstimateStatus status;

    public LeaseEstimate(
            String code,
            String label,
            int quantity,
            String description,
            String ownerId,
            List<String> tags,
            String counterparty,
            Map<String, String> attributes,
            LeaseEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.description = description;
        this.ownerId = ownerId;
        this.tags = tags;
        this.counterparty = counterparty;
        this.attributes = attributes;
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

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public LeaseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseEstimateStatus status) {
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

    public boolean canMoveTo(LeaseEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LeaseEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LeaseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lease estimate", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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
        return (double) quantity;
    }

    public LeaseEstimate copy() {
        return new LeaseEstimate(code, label, quantity, description, ownerId, tags, counterparty, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
