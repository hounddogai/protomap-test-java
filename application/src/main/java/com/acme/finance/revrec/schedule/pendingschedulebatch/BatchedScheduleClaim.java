package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A batched schedule claim. Its code is unique within a tenant. */
public final class BatchedScheduleClaim {
    private final String code;
    private final String name;
    private final String summary;
    private final Map<String, String> attributes;
    private final String counterparty;
    private final String currency;
    private final String costCenter;
    private final double score;
    private BatchedScheduleClaimStatus status;

    public BatchedScheduleClaim(
            String code,
            String name,
            String summary,
            Map<String, String> attributes,
            String counterparty,
            String currency,
            String costCenter,
            double score,
            BatchedScheduleClaimStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.attributes = attributes;
        this.counterparty = counterparty;
        this.currency = currency;
        this.costCenter = costCenter;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getScore() {
        return score;
    }

    public BatchedScheduleClaimStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedScheduleClaimStatus status) {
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

    public boolean canMoveTo(BatchedScheduleClaimStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedScheduleClaimStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedScheduleClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedScheduleClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched schedule claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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
        return score;
    }

    public BatchedScheduleClaim copy() {
        return new BatchedScheduleClaim(
                code,
                name,
                summary,
                attributes,
                counterparty,
                currency,
                costCenter,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
