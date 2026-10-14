package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A batched capital call review as the capital call team keeps it. */
public final class BatchedCapitalCallReview {
    private final String code;
    private String title;
    private String category;
    private final double principal;
    private final Map<String, String> attributes;
    private BatchedCapitalCallReviewStatus status;

    public BatchedCapitalCallReview(
            String code,
            String title,
            String category,
            double principal,
            Map<String, String> attributes,
            BatchedCapitalCallReviewStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.principal = principal;
        this.attributes = attributes;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrincipal() {
        return principal;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public BatchedCapitalCallReviewStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCapitalCallReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCapitalCallReviewStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BatchedCapitalCallReviewStatus.READY || next == BatchedCapitalCallReviewStatus.STOPPED;
            }
            case READY -> {
                return next == BatchedCapitalCallReviewStatus.DRAINING || next == BatchedCapitalCallReviewStatus.STOPPED;
            }
            case DRAINING -> {
                return next == BatchedCapitalCallReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCapitalCallReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched capital call review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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
        return principal;
    }

    public BatchedCapitalCallReview copy() {
        return new BatchedCapitalCallReview(code, title, category, principal, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
