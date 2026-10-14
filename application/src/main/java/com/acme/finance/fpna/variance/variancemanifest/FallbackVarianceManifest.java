package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.text.Text;

/** A fallback variance manifest. Its code is unique within a tenant. */
public final class FallbackVarianceManifest {
    private String code;
    private final String title;
    private final int bookingDate;
    private double interestRate;
    private int updatedAt;
    private final int tenorDays;
    private final double principal;
    private final int retries;
    private final boolean pinned;
    private FallbackVarianceManifestStatus status;

    public FallbackVarianceManifest(
            String code,
            String title,
            int bookingDate,
            double interestRate,
            int updatedAt,
            int tenorDays,
            double principal,
            int retries,
            boolean pinned,
            FallbackVarianceManifestStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.interestRate = interestRate;
        this.updatedAt = updatedAt;
        this.tenorDays = tenorDays;
        this.principal = principal;
        this.retries = retries;
        this.pinned = pinned;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public FallbackVarianceManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackVarianceManifestStatus status) {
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

    public boolean canMoveTo(FallbackVarianceManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == FallbackVarianceManifestStatus.REJECTED || next == FallbackVarianceManifestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FallbackVarianceManifestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackVarianceManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback variance manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) tenorDays * interestRate * 100.0) / 100.0;
    }

    public FallbackVarianceManifest copy() {
        return new FallbackVarianceManifest(
                code,
                title,
                bookingDate,
                interestRate,
                updatedAt,
                tenorDays,
                principal,
                retries,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
