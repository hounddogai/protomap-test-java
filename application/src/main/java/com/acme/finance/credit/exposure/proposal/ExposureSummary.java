package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a exposure summary and its current status. */
public final class ExposureSummary {
    private final String code;
    private final String label;
    private int createdAt;
    private final String contactEmail;
    private final String channel;
    private ExposureSummaryStatus status;

    public ExposureSummary(
            String code,
            String label,
            int createdAt,
            String contactEmail,
            String channel,
            ExposureSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public ExposureSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureSummaryStatus status) {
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

    public boolean canMoveTo(ExposureSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ExposureSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ExposureSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public ExposureSummary copy() {
        return new ExposureSummary(code, label, createdAt, contactEmail, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
