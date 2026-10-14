package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;

/** One rolling nexus request, with what the planners need to act on it. */
public final class RollingNexusRequest {
    private String code;
    private String title;
    private int bookingDate;
    private final double cost;
    private String glAccount;
    private RollingNexusRequestStatus status;

    public RollingNexusRequest(
            String code,
            String title,
            int bookingDate,
            double cost,
            String glAccount,
            RollingNexusRequestStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.cost = cost;
        this.glAccount = glAccount;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getCost() {
        return cost;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public RollingNexusRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNexusRequestStatus status) {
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

    public boolean canMoveTo(RollingNexusRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RollingNexusRequestStatus.REJECTED || next == RollingNexusRequestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RollingNexusRequestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingNexusRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nexus request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((cost + (double) bookingDate) * 100.0) / 100.0;
    }

    public RollingNexusRequest copy() {
        return new RollingNexusRequest(code, title, bookingDate, cost, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
