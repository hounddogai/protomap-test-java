package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;

/** A batched billing checkpoint. Its code is unique within a tenant. */
public final class BatchedBillingCheckpoint {
    private final String code;
    private String name;
    private final int attempts;
    private final int batchSize;
    private double score;
    private final double cost;
    private String locale;
    private final String contactEmail;
    private final String notes;
    private BatchedBillingCheckpointStatus status;

    public BatchedBillingCheckpoint(
            String code,
            String name,
            int attempts,
            int batchSize,
            double score,
            double cost,
            String locale,
            String contactEmail,
            String notes,
            BatchedBillingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.batchSize = batchSize;
        this.score = score;
        this.cost = cost;
        this.locale = locale;
        this.contactEmail = contactEmail;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getCost() {
        return cost;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getNotes() {
        return notes;
    }

    public BatchedBillingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedBillingCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedBillingCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == BatchedBillingCheckpointStatus.QUEUED || next == BatchedBillingCheckpointStatus.RUNNING;
            }
            case QUEUED -> {
                return next == BatchedBillingCheckpointStatus.DONE;
            }
            case RUNNING -> {
                return next == BatchedBillingCheckpointStatus.DONE || next == BatchedBillingCheckpointStatus.FAILED;
            }
            case DONE -> {
                return next == BatchedBillingCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BatchedBillingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched billing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((cost - (double) batchSize) * 100.0) / 100.0;
    }

    public BatchedBillingCheckpoint copy() {
        return new BatchedBillingCheckpoint(
                code,
                name,
                attempts,
                batchSize,
                score,
                cost,
                locale,
                contactEmail,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
