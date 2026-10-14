package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.text.Text;

/** A strict lease milestone as the lease team keeps it. */
public final class StrictLeaseMilestone {
    private String code;
    private final String title;
    private int endsAt;
    private double ratio;
    private String entityCode;
    private final double fxRate;
    private final String glAccount;
    private StrictLeaseMilestoneStatus status;

    public StrictLeaseMilestone(
            String code,
            String title,
            int endsAt,
            double ratio,
            String entityCode,
            double fxRate,
            String glAccount,
            StrictLeaseMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.fxRate = fxRate;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public StrictLeaseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLeaseMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictLeaseMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictLeaseMilestoneStatus.VALIDATED || next == StrictLeaseMilestoneStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == StrictLeaseMilestoneStatus.PUBLISHED || next == StrictLeaseMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictLeaseMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictLeaseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict lease milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) endsAt - fxRate) * 100.0) / 100.0;
    }

    public StrictLeaseMilestone copy() {
        return new StrictLeaseMilestone(code, title, endsAt, ratio, entityCode, fxRate, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
