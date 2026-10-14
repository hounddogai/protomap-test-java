package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled rating summary and its current status. */
public final class ScheduledRatingSummary {
    private final String code;
    private String name;
    private final int batchSize;
    private double ratio;
    private String glAccount;
    private String counterparty;
    private final double minimum;
    private final double score;
    private final String category;
    private final String locale;
    private ScheduledRatingSummaryStatus status;

    public ScheduledRatingSummary(
            String code,
            String name,
            int batchSize,
            double ratio,
            String glAccount,
            String counterparty,
            double minimum,
            double score,
            String category,
            String locale,
            ScheduledRatingSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.ratio = ratio;
        this.glAccount = glAccount;
        this.counterparty = counterparty;
        this.minimum = minimum;
        this.score = score;
        this.category = category;
        this.locale = locale;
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

    public int getBatchSize() {
        return batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public String getLocale() {
        return locale;
    }

    public ScheduledRatingSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRatingSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledRatingSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduledRatingSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRatingSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled rating summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) batchSize * score * 100.0) / 100.0;
    }

    public ScheduledRatingSummary copy() {
        return new ScheduledRatingSummary(
                code,
                name,
                batchSize,
                ratio,
                glAccount,
                counterparty,
                minimum,
                score,
                category,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
