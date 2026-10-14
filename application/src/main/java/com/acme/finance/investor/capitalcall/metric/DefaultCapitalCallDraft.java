package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;

/** One default capital call draft, with what the planners need to act on it. */
public final class DefaultCapitalCallDraft {
    private String code;
    private final String name;
    private final String notes;
    private double interestRate;
    private int endsAt;
    private String contactEmail;
    private DefaultCapitalCallDraftStatus status;

    public DefaultCapitalCallDraft(
            String code,
            String name,
            String notes,
            double interestRate,
            int endsAt,
            String contactEmail,
            DefaultCapitalCallDraftStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.interestRate = interestRate;
        this.endsAt = endsAt;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public DefaultCapitalCallDraftStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCapitalCallDraftStatus status) {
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

    public boolean canMoveTo(DefaultCapitalCallDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == DefaultCapitalCallDraftStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == DefaultCapitalCallDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultCapitalCallDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default capital call draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default capital call draft", code);
    }

    public double netTotal() {
        return Math.round(((double) endsAt + interestRate) * 100.0) / 100.0;
    }

    public DefaultCapitalCallDraft copy() {
        return new DefaultCapitalCallDraft(code, name, notes, interestRate, endsAt, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
