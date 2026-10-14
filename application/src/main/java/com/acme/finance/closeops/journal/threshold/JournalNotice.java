package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.text.Text;

/** A journal notice as the journal team keeps it. */
public final class JournalNotice {
    private final String code;
    private String title;
    private final double amount;
    private final boolean approved;
    private final double threshold;
    private final boolean visible;
    private int tenorDays;
    private final String timezone;
    private JournalNoticeStatus status;

    public JournalNotice(
            String code,
            String title,
            double amount,
            boolean approved,
            double threshold,
            boolean visible,
            int tenorDays,
            String timezone,
            JournalNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.approved = approved;
        this.threshold = threshold;
        this.visible = visible;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public JournalNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(JournalNoticeStatus status) {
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

    public boolean canMoveTo(JournalNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == JournalNoticeStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(JournalNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) tenorDays * amount * 100.0) / 100.0;
    }

    public JournalNotice copy() {
        return new JournalNotice(code, title, amount, approved, threshold, visible, tenorDays, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
