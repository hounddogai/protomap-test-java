package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;

/** A spend limit record as the spend limit team keeps it. */
public final class SpendLimitRecord {
    private String code;
    private String title;
    private final String summary;
    private final boolean active;
    private final String phone;
    private double amount;
    private SpendLimitRecordStatus status;

    public SpendLimitRecord(
            String code,
            String title,
            String summary,
            boolean active,
            String phone,
            double amount,
            SpendLimitRecordStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.active = active;
        this.phone = phone;
        this.amount = amount;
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

    public String getSummary() {
        return summary;
    }

    public boolean isActive() {
        return active;
    }

    public String getPhone() {
        return phone;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public SpendLimitRecordStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == SpendLimitRecordStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SpendLimitRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit record", code);
    }

    public double measuredValue() {
        return amount;
    }

    public SpendLimitRecord copy() {
        return new SpendLimitRecord(code, title, summary, active, phone, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
