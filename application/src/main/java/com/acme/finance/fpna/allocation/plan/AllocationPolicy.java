package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a allocation policy and its current status. */
public final class AllocationPolicy {
    private final String code;
    private final String label;
    private final double budget;
    private final Map<String, String> attributes;
    private final double principal;
    private AllocationPolicyStatus status;

    public AllocationPolicy(
            String code,
            String label,
            double budget,
            Map<String, String> attributes,
            double principal,
            AllocationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.attributes = attributes;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getPrincipal() {
        return principal;
    }

    public AllocationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPolicyStatus status) {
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

    public boolean canMoveTo(AllocationPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation policy %s cannot move from %s to %s", code, status, next));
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

    public double adjustedTotal() {
        return Math.round(principal * budget * 100.0) / 100.0;
    }

    public AllocationPolicy copy() {
        return new AllocationPolicy(code, label, budget, attributes, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
