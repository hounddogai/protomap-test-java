package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.text.Text;

/** One variance threshold, with what the planners need to act on it. */
public final class VarianceThreshold {
    private final String code;
    private final String name;
    private final double ceiling;
    private final double amount;
    private int revision;
    private final String ownerId;
    private final String summary;
    private final String title;
    private VarianceThresholdStatus status;

    public VarianceThreshold(
            String code,
            String name,
            double ceiling,
            double amount,
            int revision,
            String ownerId,
            String summary,
            String title,
            VarianceThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.amount = amount;
        this.revision = revision;
        this.ownerId = ownerId;
        this.summary = summary;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getAmount() {
        return amount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSummary() {
        return summary;
    }

    public String getTitle() {
        return title;
    }

    public VarianceThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == VarianceThresholdStatus.REJECTED || next == VarianceThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == VarianceThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VarianceThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) revision - ceiling) * 100.0) / 100.0;
    }

    public VarianceThreshold copy() {
        return new VarianceThreshold(code, name, ceiling, amount, revision, ownerId, summary, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
