package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A approval chain assignment. Its code is unique within a tenant. */
public final class ApprovalChainAssignment {
    private final String code;
    private String title;
    private String reviewer;
    private final double threshold;
    private final Map<String, String> attributes;
    private final String currency;
    private ApprovalChainAssignmentStatus status;

    public ApprovalChainAssignment(
            String code,
            String title,
            String reviewer,
            double threshold,
            Map<String, String> attributes,
            String currency,
            ApprovalChainAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.threshold = threshold;
        this.attributes = attributes;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getThreshold() {
        return threshold;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCurrency() {
        return currency;
    }

    public ApprovalChainAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainAssignmentStatus status) {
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

    public boolean canMoveTo(ApprovalChainAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ApprovalChainAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain assignment", code);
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
        return threshold;
    }

    public ApprovalChainAssignment copy() {
        return new ApprovalChainAssignment(code, title, reviewer, threshold, attributes, currency, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
