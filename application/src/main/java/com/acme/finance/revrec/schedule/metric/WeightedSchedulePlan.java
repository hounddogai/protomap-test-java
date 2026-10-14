package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;

/** One weighted schedule plan, with what the planners need to act on it. */
public final class WeightedSchedulePlan {
    private String code;
    private final String title;
    private String checksum;
    private final String locale;
    private final boolean archived;
    private final String glAccount;
    private final double score;
    private final String fiscalPeriod;
    private WeightedSchedulePlanStatus status;

    public WeightedSchedulePlan(
            String code,
            String title,
            String checksum,
            String locale,
            boolean archived,
            String glAccount,
            double score,
            String fiscalPeriod,
            WeightedSchedulePlanStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.locale = locale;
        this.archived = archived;
        this.glAccount = glAccount;
        this.score = score;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public WeightedSchedulePlanStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSchedulePlanStatus status) {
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

    public boolean canMoveTo(WeightedSchedulePlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedSchedulePlanStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == WeightedSchedulePlanStatus.ACTIVE || next == WeightedSchedulePlanStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == WeightedSchedulePlanStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == WeightedSchedulePlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedSchedulePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted schedule plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public WeightedSchedulePlan copy() {
        return new WeightedSchedulePlan(
                code,
                title,
                checksum,
                locale,
                archived,
                glAccount,
                score,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
