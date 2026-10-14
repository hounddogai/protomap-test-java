package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;

/** A deferral draft as the deferral team keeps it. */
public final class DeferralDraft {
    private final String code;
    private final String title;
    private final double principal;
    private final int priority;
    private final String country;
    private final int bookingDate;
    private final String locale;
    private final boolean archived;
    private final String summary;
    private final double interestRate;
    private final double fxRate;
    private DeferralDraftStatus status;

    public DeferralDraft(
            String code,
            String title,
            double principal,
            int priority,
            String country,
            int bookingDate,
            String locale,
            boolean archived,
            String summary,
            double interestRate,
            double fxRate,
            DeferralDraftStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.priority = priority;
        this.country = country;
        this.bookingDate = bookingDate;
        this.locale = locale;
        this.archived = archived;
        this.summary = summary;
        this.interestRate = interestRate;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getPriority() {
        return priority;
    }

    public String getCountry() {
        return country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public DeferralDraftStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralDraftStatus status) {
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

    public boolean canMoveTo(DeferralDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral draft", code);
    }

    public double weightedExposure() {
        return Math.round((interestRate - fxRate) * 100.0) / 100.0;
    }

    public DeferralDraft copy() {
        return new DeferralDraft(
                code,
                title,
                principal,
                priority,
                country,
                bookingDate,
                locale,
                archived,
                summary,
                interestRate,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
