package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One batched policy breach record, with what the planners need to act on it. */
public final class BatchedPolicyBreachRecord {
    private final String code;
    private final String title;
    private final double principal;
    private final String locale;
    private final String notes;
    private int updatedAt;
    private final Map<String, String> attributes;
    private final String category;
    private final String entityCode;
    private BatchedPolicyBreachRecordStatus status;

    public BatchedPolicyBreachRecord(
            String code,
            String title,
            double principal,
            String locale,
            String notes,
            int updatedAt,
            Map<String, String> attributes,
            String category,
            String entityCode,
            BatchedPolicyBreachRecordStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.locale = locale;
        this.notes = notes;
        this.updatedAt = updatedAt;
        this.attributes = attributes;
        this.category = category;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLocale() {
        return locale;
    }

    public String getNotes() {
        return notes;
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

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public BatchedPolicyBreachRecordStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPolicyBreachRecordStatus status) {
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

    public boolean canMoveTo(BatchedPolicyBreachRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(BatchedPolicyBreachRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched policy breach record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double projectedExposure() {
        return Math.round(principal * (double) updatedAt * 100.0) / 100.0;
    }

    public BatchedPolicyBreachRecord copy() {
        return new BatchedPolicyBreachRecord(
                code,
                title,
                principal,
                locale,
                notes,
                updatedAt,
                attributes,
                category,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
