package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;

/** A amortization draft as the amortization team keeps it. */
public final class AmortizationDraft {
    private String code;
    private String title;
    private final String glAccount;
    private int endsAt;
    private final double approvalLimit;
    private int tenorDays;
    private int version;
    private final int updatedAt;
    private AmortizationDraftStatus status;

    public AmortizationDraft(
            String code,
            String title,
            String glAccount,
            int endsAt,
            double approvalLimit,
            int tenorDays,
            int version,
            int updatedAt,
            AmortizationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.tenorDays = tenorDays;
        this.version = version;
        this.updatedAt = updatedAt;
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

    public String getGlAccount() {
        return glAccount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public AmortizationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AmortizationDraftStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) endsAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public AmortizationDraft copy() {
        return new AmortizationDraft(
                code,
                title,
                glAccount,
                endsAt,
                approvalLimit,
                tenorDays,
                version,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
