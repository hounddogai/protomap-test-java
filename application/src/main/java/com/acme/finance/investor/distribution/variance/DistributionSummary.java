package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;

/** A distribution summary as the distribution team keeps it. */
public final class DistributionSummary {
    private final String code;
    private final String name;
    private final String segment;
    private final int durationMinutes;
    private final String timezone;
    private final String glAccount;
    private DistributionSummaryStatus status;

    public DistributionSummary(
            String code,
            String name,
            String segment,
            int durationMinutes,
            String timezone,
            String glAccount,
            DistributionSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.timezone = timezone;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public DistributionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionSummaryStatus status) {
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

    public boolean canMoveTo(DistributionSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == DistributionSummaryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "distribution summary", code);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public DistributionSummary copy() {
        return new DistributionSummary(code, name, segment, durationMinutes, timezone, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
