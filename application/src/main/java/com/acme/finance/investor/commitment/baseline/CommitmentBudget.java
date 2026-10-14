package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;

/** One commitment budget, with what the planners need to act on it. */
public final class CommitmentBudget {
    private final String code;
    private final String title;
    private final String label;
    private final String phone;
    private final int tenorDays;
    private final String country;
    private CommitmentBudgetStatus status;

    public CommitmentBudget(
            String code,
            String title,
            String label,
            String phone,
            int tenorDays,
            String country,
            CommitmentBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.phone = phone;
        this.tenorDays = tenorDays;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public CommitmentBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentBudgetStatus status) {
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

    public boolean canMoveTo(CommitmentBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CommitmentBudgetStatus.DONE;
            }
            case DONE -> {
                return next == CommitmentBudgetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public CommitmentBudget copy() {
        return new CommitmentBudget(code, title, label, phone, tenorDays, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
