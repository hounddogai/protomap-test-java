package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a batched driver cycle and its current status. */
public final class BatchedDriverCycle {
    private final String code;
    private final String title;
    private String glAccount;
    private double fxRate;
    private final String region;
    private final String notes;
    private final String name;
    private int windowDays;
    private BatchedDriverCycleStatus status;

    public BatchedDriverCycle(
            String code,
            String title,
            String glAccount,
            double fxRate,
            String region,
            String notes,
            String name,
            int windowDays,
            BatchedDriverCycleStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.fxRate = fxRate;
        this.region = region;
        this.notes = notes;
        this.name = name;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getNotes() {
        return notes;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public BatchedDriverCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedDriverCycleStatus status) {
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

    public boolean canMoveTo(BatchedDriverCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedDriverCycleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == BatchedDriverCycleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedDriverCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched driver cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) windowDays * fxRate * 100.0) / 100.0;
    }

    public BatchedDriverCycle copy() {
        return new BatchedDriverCycle(code, title, glAccount, fxRate, region, notes, name, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
