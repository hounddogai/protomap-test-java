package com.acme.finance.revrec.billing.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One billing review, with what the planners need to act on it. */
public final class BillingReview {
    private String code;
    private String label;
    private final double amount;
    private String title;
    private final Map<String, String> attributes;
    private BillingReviewStatus status;

    public BillingReview(
            String code,
            String label,
            double amount,
            String title,
            Map<String, String> attributes,
            BillingReviewStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.title = title;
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

    public double getAmount() {
        return amount;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public BillingReviewStatus getStatus() {
        return status;
    }

    public void setStatus(BillingReviewStatus status) {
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

    public boolean canMoveTo(BillingReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingReviewStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BillingReviewStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BillingReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "billing review", code);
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

    public BillingReview copy() {
        return new BillingReview(code, label, amount, title, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
