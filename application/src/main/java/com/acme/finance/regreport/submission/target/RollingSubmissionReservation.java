package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.text.Text;

/** A rolling submission reservation. Its code is unique within a tenant. */
public final class RollingSubmissionReservation {
    private String code;
    private final String label;
    private int updatedAt;
    private final String channel;
    private final String reviewer;
    private final double weight;
    private final double cost;
    private final int durationMinutes;
    private int version;
    private final String summary;
    private final double amount;
    private RollingSubmissionReservationStatus status;

    public RollingSubmissionReservation(
            String code,
            String label,
            int updatedAt,
            String channel,
            String reviewer,
            double weight,
            double cost,
            int durationMinutes,
            int version,
            String summary,
            double amount,
            RollingSubmissionReservationStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.channel = channel;
        this.reviewer = reviewer;
        this.weight = weight;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.version = version;
        this.summary = summary;
        this.amount = amount;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChannel() {
        return channel;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getWeight() {
        return weight;
    }

    public double getCost() {
        return cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public double getAmount() {
        return amount;
    }

    public RollingSubmissionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSubmissionReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingSubmissionReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingSubmissionReservationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RollingSubmissionReservationStatus.PUBLISHED || next == RollingSubmissionReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingSubmissionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling submission reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round((double) updatedAt * amount * 100.0) / 100.0;
    }

    public RollingSubmissionReservation copy() {
        return new RollingSubmissionReservation(
                code,
                label,
                updatedAt,
                channel,
                reviewer,
                weight,
                cost,
                durationMinutes,
                version,
                summary,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
