package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;

/** One right of use claim, with what the planners need to act on it. */
public final class RightOfUseClaim {
    private String code;
    private String title;
    private int revision;
    private double minimum;
    private String glAccount;
    private final String name;
    private final int attempts;
    private RightOfUseClaimStatus status;

    public RightOfUseClaim(
            String code,
            String title,
            int revision,
            double minimum,
            String glAccount,
            String name,
            int attempts,
            RightOfUseClaimStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.name = name;
        this.attempts = attempts;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public RightOfUseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseClaimStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RightOfUseClaimStatus.REOPENED || next == RightOfUseClaimStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RightOfUseClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) attempts - minimum) * 100.0) / 100.0;
    }

    public RightOfUseClaim copy() {
        return new RightOfUseClaim(code, title, revision, minimum, glAccount, name, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
