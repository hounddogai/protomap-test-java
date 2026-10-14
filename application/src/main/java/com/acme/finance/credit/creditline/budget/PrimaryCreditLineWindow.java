package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.text.Text;

/** A primary credit line window as the credit line team keeps it. */
public final class PrimaryCreditLineWindow {
    private final String code;
    private String name;
    private String checksum;
    private int expiresAt;
    private final double interestRate;
    private PrimaryCreditLineWindowStatus status;

    public PrimaryCreditLineWindow(
            String code,
            String name,
            String checksum,
            int expiresAt,
            double interestRate,
            PrimaryCreditLineWindowStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public PrimaryCreditLineWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCreditLineWindowStatus status) {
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

    public boolean canMoveTo(PrimaryCreditLineWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == PrimaryCreditLineWindowStatus.RUNNING || next == PrimaryCreditLineWindowStatus.FAILED;
            }
            case QUEUED -> {
                return next == PrimaryCreditLineWindowStatus.RUNNING;
            }
            case RUNNING -> {
                return next == PrimaryCreditLineWindowStatus.DONE || next == PrimaryCreditLineWindowStatus.FAILED;
            }
            case DONE -> {
                return next == PrimaryCreditLineWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCreditLineWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary credit line window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary credit line window", code);
    }

    public double projectedTotal() {
        return Math.round(interestRate * (double) expiresAt * 100.0) / 100.0;
    }

    public PrimaryCreditLineWindow copy() {
        return new PrimaryCreditLineWindow(code, name, checksum, expiresAt, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
