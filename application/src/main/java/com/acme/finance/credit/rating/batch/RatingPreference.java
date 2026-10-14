package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;

/** A rating preference as the rating team keeps it. */
public final class RatingPreference {
    private String code;
    private String title;
    private int attempts;
    private int sequence;
    private double ceiling;
    private RatingPreferenceStatus status;

    public RatingPreference(
            String code,
            String title,
            int attempts,
            int sequence,
            double ceiling,
            RatingPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.sequence = sequence;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public RatingPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RatingPreferenceStatus status) {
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

    public boolean canMoveTo(RatingPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round((ceiling + (double) attempts) * 100.0) / 100.0;
    }

    public RatingPreference copy() {
        return new RatingPreference(code, title, attempts, sequence, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
