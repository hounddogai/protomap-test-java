package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;

/** One adaptive capital call window, with what the planners need to act on it. */
public final class AdaptiveCapitalCallWindow {
    private final String code;
    private final String title;
    private final double interestRate;
    private final String name;
    private final String contactEmail;
    private final double amount;
    private int startsAt;
    private final int endsAt;
    private final boolean visible;
    private AdaptiveCapitalCallWindowStatus status;

    public AdaptiveCapitalCallWindow(
            String code,
            String title,
            double interestRate,
            String name,
            String contactEmail,
            double amount,
            int startsAt,
            int endsAt,
            boolean visible,
            AdaptiveCapitalCallWindowStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.name = name;
        this.contactEmail = contactEmail;
        this.amount = amount;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getAmount() {
        return amount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public AdaptiveCapitalCallWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCapitalCallWindowStatus status) {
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

    public boolean canMoveTo(AdaptiveCapitalCallWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AdaptiveCapitalCallWindowStatus.PENDING || next == AdaptiveCapitalCallWindowStatus.CLOSED;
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
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCapitalCallWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive capital call window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive capital call window", code);
    }

    public double netTotal() {
        return Math.round(amount * (double) startsAt * 100.0) / 100.0;
    }

    public AdaptiveCapitalCallWindow copy() {
        return new AdaptiveCapitalCallWindow(
                code,
                title,
                interestRate,
                name,
                contactEmail,
                amount,
                startsAt,
                endsAt,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
