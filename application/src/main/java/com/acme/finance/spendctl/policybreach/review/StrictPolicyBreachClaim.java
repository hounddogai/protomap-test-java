package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A strict policy breach claim as the policy breach team keeps it. */
public final class StrictPolicyBreachClaim {
    private String code;
    private String label;
    private String category;
    private final double discount;
    private final boolean active;
    private final Map<String, String> attributes;
    private StrictPolicyBreachClaimStatus status;

    public StrictPolicyBreachClaim(
            String code,
            String label,
            String category,
            double discount,
            boolean active,
            Map<String, String> attributes,
            StrictPolicyBreachClaimStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.discount = discount;
        this.active = active;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isActive() {
        return active;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public StrictPolicyBreachClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPolicyBreachClaimStatus status) {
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

    public boolean canMoveTo(StrictPolicyBreachClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == StrictPolicyBreachClaimStatus.SUSPENDED;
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

    public void moveTo(StrictPolicyBreachClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict policy breach claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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
        return discount;
    }

    public StrictPolicyBreachClaim copy() {
        return new StrictPolicyBreachClaim(code, label, category, discount, active, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
