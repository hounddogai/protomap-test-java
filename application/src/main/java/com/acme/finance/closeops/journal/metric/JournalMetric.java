package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.text.Text;

/** A journal metric as the journal team keeps it. */
public final class JournalMetric {
    private final String code;
    private final String title;
    private final String glAccount;
    private int startsAt;
    private final int retries;
    private final String source;
    private final double ceiling;
    private JournalMetricStatus status;

    public JournalMetric(
            String code,
            String title,
            String glAccount,
            int startsAt,
            int retries,
            String source,
            double ceiling,
            JournalMetricStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.startsAt = startsAt;
        this.retries = retries;
        this.source = source;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getSource() {
        return source;
    }

    public double getCeiling() {
        return ceiling;
    }

    public JournalMetricStatus getStatus() {
        return status;
    }

    public void setStatus(JournalMetricStatus status) {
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

    public boolean canMoveTo(JournalMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == JournalMetricStatus.QUEUED || next == JournalMetricStatus.FAILED;
            }
            case QUEUED -> {
                return next == JournalMetricStatus.DONE || next == JournalMetricStatus.FAILED;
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

    public void moveTo(JournalMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "journal metric", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) startsAt + ceiling) * 100.0) / 100.0;
    }

    public JournalMetric copy() {
        return new JournalMetric(code, title, glAccount, startsAt, retries, source, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
