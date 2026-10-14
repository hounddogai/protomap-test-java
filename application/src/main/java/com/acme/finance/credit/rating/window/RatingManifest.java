package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;

/** A rating manifest. Its code is unique within a tenant. */
public final class RatingManifest {
    private final String code;
    private final String title;
    private final int attempts;
    private final String description;
    private final boolean approved;
    private final int valueDate;
    private final String currency;
    private final double minimum;
    private int revision;
    private final int batchSize;
    private final String glAccount;
    private RatingManifestStatus status;

    public RatingManifest(
            String code,
            String title,
            int attempts,
            String description,
            boolean approved,
            int valueDate,
            String currency,
            double minimum,
            int revision,
            int batchSize,
            String glAccount,
            RatingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.description = description;
        this.approved = approved;
        this.valueDate = valueDate;
        this.currency = currency;
        this.minimum = minimum;
        this.revision = revision;
        this.batchSize = batchSize;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getDescription() {
        return description;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public RatingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RatingManifestStatus status) {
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

    public boolean canMoveTo(RatingManifestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RatingManifestStatus.DRAINING || next == RatingManifestStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedValue() {
        return Math.round((minimum - (double) valueDate) * 100.0) / 100.0;
    }

    public RatingManifest copy() {
        return new RatingManifest(
                code,
                title,
                attempts,
                description,
                approved,
                valueDate,
                currency,
                minimum,
                revision,
                batchSize,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
