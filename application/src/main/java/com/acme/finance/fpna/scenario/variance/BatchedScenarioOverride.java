package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;

/** A batched scenario override as the scenario team keeps it. */
public final class BatchedScenarioOverride {
    private String code;
    private final String name;
    private int bookingDate;
    private String category;
    private int updatedAt;
    private final int endsAt;
    private final boolean approved;
    private final int sequence;
    private final double score;
    private final int durationMinutes;
    private final String fiscalPeriod;
    private BatchedScenarioOverrideStatus status;

    public BatchedScenarioOverride(
            String code,
            String name,
            int bookingDate,
            String category,
            int updatedAt,
            int endsAt,
            boolean approved,
            int sequence,
            double score,
            int durationMinutes,
            String fiscalPeriod,
            BatchedScenarioOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.category = category;
        this.updatedAt = updatedAt;
        this.endsAt = endsAt;
        this.approved = approved;
        this.sequence = sequence;
        this.score = score;
        this.durationMinutes = durationMinutes;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getSequence() {
        return sequence;
    }

    public double getScore() {
        return score;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public BatchedScenarioOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedScenarioOverrideStatus status) {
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

    public boolean canMoveTo(BatchedScenarioOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == BatchedScenarioOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedScenarioOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched scenario override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched scenario override", code);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public BatchedScenarioOverride copy() {
        return new BatchedScenarioOverride(
                code,
                name,
                bookingDate,
                category,
                updatedAt,
                endsAt,
                approved,
                sequence,
                score,
                durationMinutes,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
