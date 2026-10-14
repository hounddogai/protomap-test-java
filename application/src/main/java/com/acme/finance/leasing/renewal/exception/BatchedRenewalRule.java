package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.text.Text;

/** One batched renewal rule, with what the planners need to act on it. */
public final class BatchedRenewalRule {
    private final String code;
    private final String name;
    private final String summary;
    private final String phone;
    private int endsAt;
    private final double ratio;
    private final String timezone;
    private BatchedRenewalRuleStatus status;

    public BatchedRenewalRule(
            String code,
            String name,
            String summary,
            String phone,
            int endsAt,
            double ratio,
            String timezone,
            BatchedRenewalRuleStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.phone = phone;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public String getPhone() {
        return phone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public String getTimezone() {
        return timezone;
    }

    public BatchedRenewalRuleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRenewalRuleStatus status) {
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

    public boolean canMoveTo(BatchedRenewalRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedRenewalRuleStatus.GRANTED;
            }
            case GRANTED -> {
                return next == BatchedRenewalRuleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == BatchedRenewalRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedRenewalRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched renewal rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched renewal rule", code);
    }

    public double netTotal() {
        return Math.round(((double) endsAt + ratio) * 100.0) / 100.0;
    }

    public BatchedRenewalRule copy() {
        return new BatchedRenewalRule(code, name, summary, phone, endsAt, ratio, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
