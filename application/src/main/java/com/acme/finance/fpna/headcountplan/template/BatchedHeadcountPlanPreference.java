package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;

/** The record of a batched headcount plan preference and its current status. */
public final class BatchedHeadcountPlanPreference {
    private final String code;
    private final String label;
    private final String source;
    private final String title;
    private final int tenorDays;
    private int createdAt;
    private final String summary;
    private final int retries;
    private final String unit;
    private final int valueDate;
    private final int limit;
    private BatchedHeadcountPlanPreferenceStatus status;

    public BatchedHeadcountPlanPreference(
            String code,
            String label,
            String source,
            String title,
            int tenorDays,
            int createdAt,
            String summary,
            int retries,
            String unit,
            int valueDate,
            int limit,
            BatchedHeadcountPlanPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.title = title;
        this.tenorDays = tenorDays;
        this.createdAt = createdAt;
        this.summary = summary;
        this.retries = retries;
        this.unit = unit;
        this.valueDate = valueDate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public int getRetries() {
        return retries;
    }

    public String getUnit() {
        return unit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getLimit() {
        return limit;
    }

    public BatchedHeadcountPlanPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedHeadcountPlanPreferenceStatus status) {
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

    public boolean canMoveTo(BatchedHeadcountPlanPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedHeadcountPlanPreferenceStatus.REVOKED;
            }
            case GRANTED -> {
                return next == BatchedHeadcountPlanPreferenceStatus.REVOKED || next == BatchedHeadcountPlanPreferenceStatus.EXPIRED;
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

    public void moveTo(BatchedHeadcountPlanPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched headcount plan preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) createdAt + (double) retries) * 100.0) / 100.0;
    }

    public BatchedHeadcountPlanPreference copy() {
        return new BatchedHeadcountPlanPreference(
                code,
                label,
                source,
                title,
                tenorDays,
                createdAt,
                summary,
                retries,
                unit,
                valueDate,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
