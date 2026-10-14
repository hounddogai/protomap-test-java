package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;

/** One weighted pool baseline, with what the planners need to act on it. */
public final class WeightedPoolBaseline {
    private String code;
    private String title;
    private final double score;
    private final String checksum;
    private String locale;
    private final String reviewer;
    private WeightedPoolBaselineStatus status;

    public WeightedPoolBaseline(
            String code,
            String title,
            double score,
            String checksum,
            String locale,
            String reviewer,
            WeightedPoolBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.checksum = checksum;
        this.locale = locale;
        this.reviewer = reviewer;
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

    public double getScore() {
        return score;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getReviewer() {
        return reviewer;
    }

    public WeightedPoolBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPoolBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedPoolBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedPoolBaselineStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPoolBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted pool baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted pool baseline", code);
    }

    public double measuredValue() {
        return score;
    }

    public WeightedPoolBaseline copy() {
        return new WeightedPoolBaseline(code, title, score, checksum, locale, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
