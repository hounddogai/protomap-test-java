package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.text.Text;

/** One journal tier, with what the planners need to act on it. */
public final class JournalTier {
    private String code;
    private final String title;
    private String channel;
    private final boolean pinned;
    private int retries;
    private final double rate;
    private final double approvalLimit;
    private final String name;
    private final int valueDate;
    private JournalTierStatus status;

    public JournalTier(
            String code,
            String title,
            String channel,
            boolean pinned,
            int retries,
            double rate,
            double approvalLimit,
            String name,
            int valueDate,
            JournalTierStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.pinned = pinned;
        this.retries = retries;
        this.rate = rate;
        this.approvalLimit = approvalLimit;
        this.name = name;
        this.valueDate = valueDate;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getRate() {
        return rate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public JournalTierStatus getStatus() {
        return status;
    }

    public void setStatus(JournalTierStatus status) {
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

    public boolean canMoveTo(JournalTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == JournalTierStatus.GRANTED || next == JournalTierStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == JournalTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(JournalTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "journal tier", code);
    }

    public double adjustedTotal() {
        return Math.round((rate + approvalLimit) * 100.0) / 100.0;
    }

    public JournalTier copy() {
        return new JournalTier(code, title, channel, pinned, retries, rate, approvalLimit, name, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
